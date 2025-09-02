package br.org.abramus.ddex.model.rdrn;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import org.junit.jupiter.api.Test;

import java.io.StringReader;
import java.io.StringWriter;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Test class to verify XML binding of the DDEX RDR-N model classes.
 */
public class XmlBindingTest {

    @Test
    public void testCommentXmlBinding() throws JAXBException {
        // Create a Comment object
        Comment comment = new Comment("This is a test comment", "en-US");

        // Marshal to XML
        JAXBContext context = JAXBContext.newInstance(Comment.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        
        StringWriter writer = new StringWriter();
        marshaller.marshal(comment, writer);
        String xml = writer.toString();
        
        System.out.println("Marshalled XML: " + xml);
        
        // Unmarshal back to object
        Unmarshaller unmarshaller = context.createUnmarshaller();
        Comment unmarshalledComment = (Comment) unmarshaller.unmarshal(new StringReader(xml));
        
        // Verify
        assertNotNull(unmarshalledComment);
        assertEquals(comment.getValue(), unmarshalledComment.getValue());
        assertEquals(comment.getLanguageAndScriptCode(), unmarshalledComment.getLanguageAndScriptCode());
    }
    
    @Test
    public void testContactIdXmlBinding() throws JAXBException {
        // Create a ContactId object
        ContactId contactId = new ContactId(
            Arrays.asList("test@example.com", "info@example.com"),
            Arrays.asList("+1234567890", "+0987654321"),
            Arrays.asList("+1122334455")
        );

        // Marshal to XML
        JAXBContext context = JAXBContext.newInstance(ContactId.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        
        StringWriter writer = new StringWriter();
        marshaller.marshal(contactId, writer);
        String xml = writer.toString();
        
        System.out.println("Marshalled XML: " + xml);
        
        // Unmarshal back to object
        Unmarshaller unmarshaller = context.createUnmarshaller();
        ContactId unmarshalledContactId = (ContactId) unmarshaller.unmarshal(new StringReader(xml));
        
        // Verify
        assertNotNull(unmarshalledContactId);
        assertEquals(contactId.getEmailAddress().size(), unmarshalledContactId.getEmailAddress().size());
        assertEquals(contactId.getPhoneNumber().size(), unmarshalledContactId.getPhoneNumber().size());
        assertEquals(contactId.getFaxNumber().size(), unmarshalledContactId.getFaxNumber().size());
    }
    
    @Test
    public void testContainerFormatXmlBinding() throws JAXBException {
        // Create a ContainerFormat object
        ContainerFormat containerFormat = new ContainerFormat("MP4", "ddex", "UserValue");

        // Marshal to XML
        JAXBContext context = JAXBContext.newInstance(ContainerFormat.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        
        StringWriter writer = new StringWriter();
        marshaller.marshal(containerFormat, writer);
        String xml = writer.toString();
        
        System.out.println("Marshalled XML: " + xml);
        
        // Unmarshal back to object
        Unmarshaller unmarshaller = context.createUnmarshaller();
        ContainerFormat unmarshalledFormat = (ContainerFormat) unmarshaller.unmarshal(new StringReader(xml));
        
        // Verify
        assertNotNull(unmarshalledFormat);
        assertEquals(containerFormat.getValue(), unmarshalledFormat.getValue());
        assertEquals(containerFormat.getNamespace(), unmarshalledFormat.getNamespace());
        assertEquals(containerFormat.getUserDefinedValue(), unmarshalledFormat.getUserDefinedValue());
    }
    
    @Test
    public void testVersionTypeXmlBinding() throws JAXBException {
        // Create a VersionType object
        VersionType versionType = new VersionType("ddex", "CustomVersion", "AlbumVersion");

        // Marshal to XML
        JAXBContext context = JAXBContext.newInstance(VersionType.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        
        StringWriter writer = new StringWriter();
        marshaller.marshal(versionType, writer);
        String xml = writer.toString();
        
        System.out.println("Marshalled XML: " + xml);
        
        // Unmarshal back to object
        Unmarshaller unmarshaller = context.createUnmarshaller();
        VersionType unmarshalledVersionType = (VersionType) unmarshaller.unmarshal(new StringReader(xml));
        
        // Verify
        assertNotNull(unmarshalledVersionType);
        assertEquals(versionType.getValue(), unmarshalledVersionType.getValue());
        assertEquals(versionType.getNamespace(), unmarshalledVersionType.getNamespace());
        assertEquals(versionType.getUserDefinedValue(), unmarshalledVersionType.getUserDefinedValue());
    }
}