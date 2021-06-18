package es.gossan.core.dto;

import java.util.ArrayList;
import java.util.List;

public class ErrorDTO {
    private Boolean error;
    private List<String> messages;

    public ErrorDTO() {
    }

    public void addMessage(String msg) {
        if (messages == null)
            messages = new ArrayList<String>();
        messages.add(msg);
        if (!Boolean.TRUE.equals(error))
            error = Boolean.TRUE;
    }

    public String sumary() {
        if (messages == null || messages.isEmpty())
            return "";
        StringBuilder sbuild = new StringBuilder();
        for (String aviso : messages) {
            sbuild.append(", ").append(aviso);
        }
        return sbuild.substring(2);
    }

    public Boolean getError() {
        return error;
    }

    public void setError(Boolean error) {
        this.error = error;
    }

    public List<String> getMessages() {
        return messages;
    }

    public void setMessages(List<String> messages) {
        this.messages = messages;
    }

}
