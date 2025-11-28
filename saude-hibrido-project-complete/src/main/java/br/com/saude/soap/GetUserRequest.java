package br.com.saude.soap;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "getUserRequest", namespace = "http://saude.com/ws/users")
@XmlType(name = "getUserRequest", namespace = "http://saude.com/ws/users")
public class GetUserRequest {
    private Long id;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
}
