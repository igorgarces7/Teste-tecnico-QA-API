# 🐶 Dog API Automation Test

Este projeto realiza a automação de testes de API para o site [Dog CEO](https://dog.ceo/dog-api/), utilizando Java e RestAssured.

## 🚀 Tecnologias
- **Java 17**
- **RestAssured** (Validação de Endpoints)
- **JUnit 5** (Runner dos testes)
- **Gradle** (Gestão de dependências)

## 🧪 Endpoints Testados
Conforme os requisitos do desafio:
- `GET /breeds/list/all`: Valida a listagem completa de raças.
- `GET /breed/{breed}/images`: Valida o retorno de imagens de uma raça específica.
- `GET /breeds/image/random`: Valida a geração de uma imagem aleatória.

## 📦 Como executar
Não é necessário ter o Gradle instalado, apenas o Java 17+.
1. Clone o repositório.
2. No terminal, execute:
   ```bash
   ./gradlew test
3. O relatório de execução ficará disponível em: build/reports/tests/test/index.html