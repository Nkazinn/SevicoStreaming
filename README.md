# Plataforma de Streaming

## Status do projeto
- Em desenvolvimento

## Tecnologias que serão aplicadas

- Linguagem: Java foi a escolhida
- IDE: Utilizo Apache NetBeans IDE 13
- Banco de Dados: MySQL para persistência
- Tipo: Sistema Multiplataforma

## Time de Desenvolvimento
- No momento somente eu: Duwann

## Objetivo do software 
O objetivo da Plataforma de Streaming é criar um espaço onde os usuários encontrem tudo em um unico aplicativo de forma simple. O sistema visa oferecer a experiência de assistir e ler sem precisar trocar de 
aplicativos, além de permitir que os usuários contribuam com sugestões para o catálogo e etc.

## Funcionalidades do Sistema

. Login e Permissões:
- Acesso restrito a usuários autorizados.

. Busca no catálogo:
- Busca por livros, animes, séries e mangás. Caso não encontre, envie uma sugestão para adicionarmos"

. Avaliação por Notas:
- Usuários avaliam livros, séries e animes com notas.

. Críticas e Sugestões:
- Usuários podem sugerir adições ao catálogo e enviar críticas sobre o app.

## Funcionalidades Futuras:
 . Área de Comentários:
- Usuários vão poder comentar em episódios, séries, livros, animes e interagirem entre si.

. Lista de Favoritos:
- Opção para salvar conteúdos favoritos.

. Mais Melhorias:
- Outras funções serão adicionadas com base no feedback dos usuários.

## Refatorações e Princípios SOLID Aplicados

Durante esta etapa (Etapa 6), o código foi **refatorado** para aplicar princípios de projeto SOLID, com foco especial em **responsabilidade única (S)** e **aberto/fechado (O)**.  

**Principais mudanças:**
- **Service/**: novas classes para concentrar a lógica de negócio, retirando-a das Views.  
- **Validacao/**: classes criadas para tratar exclusivamente das validações.  
- **View/**: telas Swing simplificadas, agora apenas chamam Services e Validators.  
- **Persistence/Criptografia.java**: troca de MD5 por SHA, garantindo segurança e responsabilidade única.  
- **DAO/**: mantiveram a responsabilidade de acesso a dados, com ajustes pontuais para integração com os Services.  

Essas mudanças deixaram o sistema **mais organizado, reutilizável e fácil de manter**, preparando o código para futuras expansões e integração com o ambiente web.