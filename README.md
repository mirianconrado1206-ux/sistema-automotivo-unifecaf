# Sistema Automotivo: Gestão de Estoque de Veículos

Aplicação web para uma concessionária controlar seus carros e motos. Permite cadastrar, consultar, filtrar, atualizar e excluir veículos.

Projeto acadêmico da disciplina Object Oriented Programming, UniFECAF.
Autora: Miriam Conrado Fernandes.

## Telas

**Lista de veículos**

![Lista de veículos](docs/02_lista_veiculos.jpg)

**Filtro por tipo**

![Filtro mostrando motos](docs/03_filtro_motos.jpg)

**Edição de preço, quilometragem e status**

![Edição de um veículo](docs/04_edicao.jpg)

**Exclusão**

![Lista após excluir um veículo](docs/06_exclusao.jpg)

## Tecnologias

Java 21, Spring Boot 4.2.0, Spring Web, Spring Data JPA, Bean Validation, MySQL 8.4, Maven e H2 (somente nos testes).

## Programação Orientada a Objetos

- **Abstração:** `Veiculo` é uma classe abstrata com o que todo veículo tem em comum.
- **Herança:** `Carro` e `Moto` herdam de `Veiculo`.
- **Polimorfismo:** cada subclasse implementa o seu `getTipo()` e sobrescreve `descricaoResumida()`.
- **Encapsulamento:** os atributos são privados e acessados por métodos.

## Organização do código

| Pasta | O que faz |
|---|---|
| `model` | Entidades e hierarquia de classes |
| `dto` | Dados recebidos pela API |
| `repository` | Acesso ao banco |
| `service` | Regras de negócio |
| `controller` | Endpoints REST |
| `exception` | Tratamento de erros |
| `resources/static` | Tela usada no navegador |

## Como executar

É preciso ter Java 21 e MySQL 8.4 instalados. A configuração padrão usa o usuário `root` e a senha `root`, apenas para ambiente local. Para usar outra, defina as variáveis `DB_USER` e `DB_PASSWORD`. O banco `sistema_automotivo` é criado sozinho na primeira execução.

**Pelo IntelliJ IDEA:** abra a pasta do projeto e execute a classe `SistemaAutomotivoApplication`.

**Pelo terminal, com Maven instalado:** `mvn spring-boot:run`

Quem preferir Docker para o banco pode rodar antes `docker compose up -d`.

Depois, acesse http://localhost:8080

## API

| Método | Rota | Ação |
|---|---|---|
| GET | `/api/veiculos` | Lista e filtra |
| GET | `/api/veiculos/{id}` | Consulta um veículo |
| POST | `/api/veiculos` | Cadastra |
| PUT | `/api/veiculos/{id}` | Atualiza |
| DELETE | `/api/veiculos/{id}` | Exclui |
| GET, POST | `/api/marcas` | Marcas |
| GET, POST | `/api/modelos` | Modelos |

Filtros aceitos: `tipo`, `marca`, `modelo`, `ano`, `status`, `precoMin` e `precoMax`.

## Regras tratadas

- Não permite marca repetida, nem modelo repetido na mesma marca.
- Carro exige quantidade de portas e combustível.
- Moto exige cilindradas e tipo de partida.
- O tipo do veículo não muda depois do cadastro.
- Dados inválidos retornam 400 e registro inexistente retorna 404.

## Testes

`mvn test` cadastra um carro e uma moto em um banco temporário e confere o filtro por tipo.
