---
name: spring_boot_api_generator
description: Executa a criação de endpoints de REST API em projetos Java/Spring Boot. Use esta skill sempre que o usuário pedir para criar ou alterar uma API, garantindo a aplicação de MVC, DIP e testes de integração.
version: "1.0.0"
tags:
  - java
  - spring-boot
  - rest-api
---

# Padrões e Workflow para Geração de REST API Spring Boot

Esta skill define as regras inegociáveis de arquitetura e o passo a passo exato para a criação de APIs. Não pule nenhuma etapa.

## 1. Workflow de Execução Obrigatório
Siga exatamente esta ordem ao criar uma nova funcionalidade:
1. **Entidades e DTOs:** Crie a Entidade (Model) e os DTOs de Request/Response.
2. **Repository:** Crie a interface de persistência.
3. **Service (Interface):** Crie a interface do serviço definindo o contrato.
4. **Service (Implementação):** Implemente a lógica de negócio e as validações.
5. **Testes de Integração:** Crie os testes BDD na camada de Service usando H2.
6. **Controller:** Crie o gateway da API aplicando o envelopamento de resposta.

---

## 2. Regras de Arquitetura e Código

### Separação de Camadas e Restrições
- **Controller:** Atua APENAS como gateway API. Proibido conter lógica de negócio, acesso a dados ou injeção direta de `Repository`. O fluxo deve ser: `Controller -> Service (Interface) -> Repository`.
- **Service Layer:** Centraliza toda a lógica. Módulos de alto nível não podem depender de implementações de banco de dados/frameworks. Use sempre injeção de dependência via construtor (nunca use `@Autowired` em campos).
- **DTOs:** Nunca exponha Entidades (JPA/Hibernate) diretamente nos Controllers. Use DTOs.
- **Validação de Entidades:** Métodos que atribuem valores a entidades devem validar a entrada. Números não podem ser `0`, Strings não podem ser vazias. Em caso de falha, dispare `IllegalArgumentException`.

### Estrutura de Pastas Esperada
src/main/java/com/projeto/
├── controller/  # RestControllers e Envelopes de Resposta
├── service/     # Interfaces e Implementações concretas 
├── repository/  # Interfaces de persistência
├── model/       # Entidades de domínio e DTOs

---

## 3. Padrão de Envelopamento de Resposta (Inviolável)
Todas as respostas (sucesso ou erro) devolvidas ao cliente HTTP devem obrigatoriamente ser envelopadas em um JSON padrão. É estritamente proibido retornar a Entidade ou o DTO solto no corpo da resposta.

### Estrutura do Envelope (Wrapper)
```json
{
  "status": 200,
  "success": true,
  "message": "Mensagem descritiva",
  "data": { ... }, 
  "timestamp": "2026-06-21T15:30:00Z"
}

## 4. Padrões de Testes de Integração
### Requisitos e Metodologia (Caixa-Preta)
- **Isolamento:** Use o banco de dados em memória H2 para os testes.
- **Cobertura:** Todos os métodos definidos na interface de serviço devem ter testes de integração validados contra o Repository.
- **Classes de Equivalência:** Aplique testes de caixa-preta. É obrigatório criar testes para cenários de insucesso (ex: testar campo obrigatório enviando null e formato inválido) e validar se a exception disparada está correta.

## 5. Critério de Aceite (Quality Gate)
Como última etapa do workflow, você deve obrigatoriamente abrir o terminal do ambiente e executar o comando de testes do projeto (ex: mvn test). O código gerado só será considerado entregue e concluído se 100% dos testes passarem com sucesso.