# Documentação da Aplicação Cliente REST – Consulta de CEP

**Equipe:** [Nome do Integrante 1], [Nome do Integrante 2], [Nome do Integrante 3]  
**Link do Pitch (até 3 minutos):** [Inserir link do vídeo aqui]  
**Repositório GitHub (opcional):** [Inserir link do repositório aqui]

---

## 1. Descrição Geral da API REST Utilizada

Para este projeto, foi utilizado o serviço Web **ViaCEP** (`https://viacep.com.br/`), uma API pública e gratuita que segue o estilo arquitetural **REST (Representational State Transfer)**.

O objetivo do serviço é fornecer consultas de Códigos de Endereçamento Postal (CEP) de todo o Brasil. A comunicação ocorre sobre o protocolo HTTP/HTTPS, utilizando métodos padronizados (como `GET`) e retornando a representação dos recursos consultados em formatos estruturados, sendo o **JSON** o formato adotado nesta aplicação cliente.

---

## 2. Descrição das Chamadas do Cliente à API

A aplicação cliente desktop (desenvolvida em Java Swing utilizando `java.net.http.HttpClient`) realiza a seguinte chamada à API REST:

### Consulta de Endereço por CEP
* **Método HTTP:** `GET`
* **URL do Recurso:** `https://viacep.com.br/ws/{cep}/json/`
  * *Parâmetro de rota (`{cep}`):* String numérica de exatamente 8 dígitos (sem hífens ou espaços). Exemplo: `https://viacep.com.br/ws/37701000/json/`
* **Forma de Autenticação:** A API ViaCEP é de acesso **público e aberto**, não exigindo chaves de API (*API Keys*), tokens de acesso (*Bearer Token*) ou cabeçalhos de autenticação para realizar consultas.
* **Códigos de Resposta Esperados:**
  * `200 OK`: Requisição processada com sucesso. Retorna o JSON com os dados do endereço (ou `{"erro": true}` caso o CEP possua formato válido, mas não exista na base).
  * `400 Bad Request`: Formato de CEP inválido.

#### Exemplo de Representação do Recurso (Resposta JSON)
Ao realizar uma requisição `GET` para `https://viacep.com.br/ws/37701000/json/`, o serviço retorna a seguinte representação em JSON:

```json
{
  "cep": "37701-000",
  "logradouro": "Rua Assis Figueiredo",
  "complemento": "até 800/801",
  "unidade": "",
  "bairro": "Centro",
  "localidade": "Poços de Caldas",
  "uf": "MG",
  "estado": "Minas Gerais",
  "regiao": "Sudeste",
  "ibge": "3151800",
  "gia": "",
  "ddd": "35",
  "siafi": "5035"
}
```

---

## 3. Instruções para Execução do Teste Operacional

### Pré-requisitos
* **Java Development Kit (JDK) 17** ou superior instalado.
* Conexão ativa com a internet para acesso à API ViaCEP.

### Opção 1: Executando via arquivo `.jar` (Terminal)
1. Extraia o arquivo compactado do projeto (`ClienteRestCEP.zip`) ou acesse a pasta do projeto.
2. Abra o terminal na pasta raiz do projeto (`ClienteRestCEP`).
3. Execute o comando abaixo para iniciar a aplicação desktop:
   ```bash
   java -jar target/ClienteRestCEP-1.0.jar
   ```

### Opção 2: Executando via Apache NetBeans
1. Abra o **Apache NetBeans** (ou clone o repositório GitHub diretamente pela IDE).
2. Vá em **File > Open Project** e selecione a pasta `ClienteRestCEP` (o NetBeans reconhecerá automaticamente como um projeto Maven pelo arquivo `pom.xml`).
3. Clique com o botão direito sobre o projeto e selecione **Run** (ou pressione `F6`).

### Roteiro de Teste na Interface
1. Com a janela **"Cliente REST - Consulta CEP"** aberta, digite um CEP válido de 8 dígitos no campo de texto (exemplo: `37701000` ou `01001000`).
2. Clique no botão **"Buscar (GET)"**.
3. **Resultado esperado:** A área de texto central exibirá `Status HTTP: 200` seguido pela representação completa do endereço em formato JSON retornada pela API.
4. *(Teste de validação)*: Caso seja digitado um valor com menos ou mais de 8 números, a aplicação exibirá uma caixa de alerta solicitando um CEP válido antes de disparar a requisição.
