📌 Sistema de Cálculo de Impostos — Contribuintes (Java)
-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

🎓 Descrição:
-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
Aplicação em Java para leitura de N contribuintes (informado pelo usuário), classificados como Pessoa Física (Individual) ou Pessoa Jurídica (Company). O sistema calcula o imposto individual de cada contribuinte e o total 
arrecadado, conforme regras definidas no enunciado.

🧾 Regras de Cálculo (Resumo):
-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
👤 Pessoa Física:
-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
renda < 20.000 → 15%

renda ≥ 20.000 → 25%

dedução: 50% dos gastos com saúde

🏢 Pessoa Jurídica:
-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
16% (padrão)

14% se > 10 funcionários

🧠 Este projeto demonstra as seguintes competências:
-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
✅ Design bem estruturado com separação de responsabilidades

✅ Reutilização de código através de herança

✅ Flexibilidade para adicionar novos tipos de contribuintes

✅ Manutenibilidade com código limpo e bem organizado

✅ Fácil testabilidade de cada classe independentemente

✅ Domínio de conceitos OOP avançados

✨ Programação Orientada a Objetos - Implementação completa dos pilares da OOP
-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
🏛️ Design Patterns - Padrão Template Method (método abstrato)

📚 Collections - Uso de List e ArrayList

🔐 Encapsulamento - Proteção de dados com getters/setters

🔄 Polimorfismo - Implementações diferentes de um contrato

📝 Código Limpo - Estrutura organizada e legível

🧪 Lógica de Negócio - Regras de cálculo implementadas corretamente

🧩 Arquitetura (POO):
-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
TaxPayer (classe abstrata) define o contrato tax() e padroniza saída com toString().

Individual e Company herdam de TaxPayer e sobrescrevem tax() com regras específicas.

O programa utiliza List<TaxPayer> para armazenar diferentes tipos e calcular impostos via polimorfismo.


        
