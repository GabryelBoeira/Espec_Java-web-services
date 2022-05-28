//
// Este arquivo foi gerado pela Eclipse Implementation of JAXB, v3.0.0 
// Consulte https://eclipse-ee4j.github.io/jaxb-ri 
// Todas as modificações neste arquivo serão perdidas após a recompilação do esquema de origem. 
// Gerado em: 2022.05.25 às 12:23:57 AM BRT 
//


package br.model;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de aluno complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="aluno"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element ref="{}Disciplina" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *       &lt;attribute name="nome" type="{http://www.w3.org/2001/XMLSchema}string" /&gt;
 *       &lt;attribute name="id" use="required" type="{http://www.w3.org/2001/XMLSchema}int" /&gt;
 *       &lt;attribute name="ra" use="required" type="{http://www.w3.org/2001/XMLSchema}string" /&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "aluno", propOrder = {
    "disciplina"
})
public class Aluno {

    @XmlElement(name = "Disciplina")
    protected List<Disciplina> disciplina;
    @XmlAttribute(name = "nome")
    protected String nome;
    @XmlAttribute(name = "id", required = true)
    protected int id;
    @XmlAttribute(name = "ra", required = true)
    protected String ra;

    public Aluno() {
    }

    public Aluno(int id, String ra, String nome) {
        this.nome = nome;
        this.id = id;
        this.ra = ra;
    }

    public Aluno(int id, String nome, String ra, List<Disciplina> disciplina) {
        this.disciplina = disciplina;
        this.nome = nome;
        this.id = id;
        this.ra = ra;
    }

    /**
     * Gets the value of the disciplina property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the disciplina property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDisciplina().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link Disciplina }
     * 
     * 
     */
    public List<Disciplina> getDisciplina() {
        if (disciplina == null) {
            disciplina = new ArrayList<Disciplina>();
        }
        return this.disciplina;
    }

    /**
     * Obtém o valor da propriedade nome.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNome() {
        return nome;
    }

    /**
     * Define o valor da propriedade nome.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNome(String value) {
        this.nome = value;
    }

    /**
     * Obtém o valor da propriedade id.
     * 
     */
    public int getId() {
        return id;
    }

    /**
     * Define o valor da propriedade id.
     * 
     */
    public void setId(int value) {
        this.id = value;
    }

    /**
     * Obtém o valor da propriedade ra.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRa() {
        return ra;
    }

    /**
     * Define o valor da propriedade ra.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRa(String value) {
        this.ra = value;
    }

}
