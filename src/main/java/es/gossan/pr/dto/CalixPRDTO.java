package es.gossan.pr.dto;

import es.gossan.core.dto.BasicDTO;

public class CalixPRDTO extends BasicDTO {
    /**
     * 
     */
    private static final long serialVersionUID = 3793874005036809748L;
    private String username;
    private String passwd;
    private String urlService;
    private String nodeName;

    public CalixPRDTO() {
    }

    public CalixPRDTO(Long id) {
        setId(id);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswd() {
        return passwd;
    }

    public void setPasswd(String passwd) {
        this.passwd = passwd;
    }

    public String getUrlService() {
        return urlService;
    }

    public void setUrlService(String urlService) {
        this.urlService = urlService;
    }

    public String getNodeName() {
        return nodeName;
    }

    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

}
