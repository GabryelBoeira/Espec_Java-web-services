//
// Este arquivo foi gerado pela Eclipse Implementation of JAXB, v3.0.0 
// Consulte https://eclipse-ee4j.github.io/jaxb-ri 
// Todas as modificações neste arquivo serão perdidas após a recompilação do esquema de origem. 
// Gerado em: 2022.05.25 às 12:23:57 AM BRT 
//


package br.model;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the generated package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _Aluno_QNAME = new QName("", "Aluno");
    private final static QName _Disciplina_QNAME = new QName("", "Disciplina");
    private final static QName _Alunos_QNAME = new QName("", "Alunos");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: generated
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link Aluno }
     * 
     */
    public Aluno createAluno() {
        return new Aluno();
    }

    /**
     * Create an instance of {@link Disciplina }
     * 
     */
    public Disciplina createDisciplina() {
        return new Disciplina();
    }

    /**
     * Create an instance of {@link Alunos }
     * 
     */
    public Alunos createAlunos() {
        return new Alunos();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Aluno }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Aluno }{@code >}
     */
    @XmlElementDecl(namespace = "", name = "Aluno")
    public JAXBElement<Aluno> createAluno(Aluno value) {
        return new JAXBElement<Aluno>(_Aluno_QNAME, Aluno.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Disciplina }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Disciplina }{@code >}
     */
    @XmlElementDecl(namespace = "", name = "Disciplina")
    public JAXBElement<Disciplina> createDisciplina(Disciplina value) {
        return new JAXBElement<Disciplina>(_Disciplina_QNAME, Disciplina.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Alunos }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Alunos }{@code >}
     */
    @XmlElementDecl(namespace = "", name = "Alunos")
    public JAXBElement<Alunos> createAlunos(Alunos value) {
        return new JAXBElement<Alunos>(_Alunos_QNAME, Alunos.class, null, value);
    }

}
