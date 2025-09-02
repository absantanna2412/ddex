# DDEX RDR-N Model Classes

Este pacote contém classes modelo em Java que correspondem aos elementos e atributos XML definidos no esquema **DDEX RDR-N (Recording Data and Rights Notification)**.

---

## 📖 Visão Geral

As classes deste pacote foram projetadas para serem usadas com **JAXB (Jakarta XML Binding)** para serialização e desserialização de XML.  
Elas seguem um padrão consistente:

- Cada classe corresponde a um *complex type* no esquema `rdr-notification.xsd`.
- As classes usam anotações **JAXB** para mapear campos Java para elementos e atributos XML.
- Anotações do **Lombok** são usadas para reduzir código repetitivo (*boilerplate*).

---

## 📂 Classes Disponíveis

### 🔹 Tipos Básicos
- **Comment** – Representa um comentário de texto com informações de idioma.
- **ContactId** – Contém informações de contato (e-mail, telefone, fax).
- **ContainerFormat** – Representa um formato de contêiner de mídia.
- **ContributorRole** – Representa o papel de um colaborador.
- **CourtesyLine** – Representa uma linha de cortesia com informações de idioma.
- **CurrentTerritoryCode** – Representa um código de território.
- **Description** – Representa uma descrição com informações de idioma.

### 🔹 Tipos Complexos
- **CatalogNumber** – Representa um número de catálogo.
- **DeclarationOfSoundRecordingRightsClaimMessage** – Classe raiz da mensagem.
- **MessageHeader** – Contém informações de cabeçalho da mensagem.
- **Party** – Representa uma parte (pessoa ou organização).
- **ProprietaryId** – Representa um identificador proprietário.
- **ResourceList** – Contém uma lista de recursos.
- **SoundRecording** – Representa uma gravação sonora.
- **SoundRecordingId** – Representa um identificador de gravação sonora.
- **SoundRecordingType** – Representa um tipo de gravação sonora.

---

## 💻 Exemplo de Uso

Aqui está um exemplo de como usar essas classes para criar e interpretar XML:

```java
// Criar objetos
Comment comment = new Comment("Este é um comentário de teste", "pt-BR");
ContactId contactId = new ContactId(
    Arrays.asList("teste@example.com"),
    Arrays.asList("+5511999999999"),
    Arrays.asList("+551122334455")
);

// Serializar para XML
JAXBContext context = JAXBContext.newInstance(Comment.class, ContactId.class);
Marshaller marshaller = context.createMarshaller();
marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
marshaller.marshal(comment, System.out);

// Desserializar de XML
String xml = "<Comment LanguageAndScriptCode=\"pt-BR\">Este é um comentário de teste</Comment>";
Unmarshaller unmarshaller = context.createUnmarshaller();
Comment unmarshalledComment = (Comment) unmarshaller.unmarshal(new StringReader(xml));
