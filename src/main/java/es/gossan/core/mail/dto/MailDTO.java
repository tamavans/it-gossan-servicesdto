package es.gossan.core.mail.dto;

import java.io.Serializable;
import java.util.List;

public class MailDTO implements Serializable {
    /**
     * serial uid
     */
    private static final long serialVersionUID = 3880930339644363859L;
    private String from;
    private String fromName;
    private String reply;
    private String replyName;
    private String subject;
    private String template;
    private List<String> mails;
    private List<String> ccmails;
    private List<String> bccmails;

    public MailDTO() {
    }

    /**
     * @return the from
     */
    public String getFrom() {
        return from;
    }

    /**
     * @param from
     *            the from to set
     */
    public void setFrom(String from) {
        this.from = from;
    }

    /**
     * @return the fromName
     */
    public String getFromName() {
        return fromName;
    }

    /**
     * @param fromName
     *            the fromName to set
     */
    public void setFromName(String fromName) {
        this.fromName = fromName;
    }

    /**
     * @return the reply
     */
    public String getReply() {
        return reply;
    }

    /**
     * @param reply
     *            the reply to set
     */
    public void setReply(String reply) {
        this.reply = reply;
    }

    /**
     * @return the replyName
     */
    public String getReplyName() {
        return replyName;
    }

    /**
     * @param replyName
     *            the replyName to set
     */
    public void setReplyName(String replyName) {
        this.replyName = replyName;
    }

    /**
     * @return the subject
     */
    public String getSubject() {
        return subject;
    }

    /**
     * @param subject
     *            the subject to set
     */
    public void setSubject(String subject) {
        this.subject = subject;
    }

    /**
     * @return the template
     */
    public String getTemplate() {
        return template;
    }

    /**
     * @param template
     *            the template to set
     */
    public void setTemplate(String template) {
        this.template = template;
    }

    /**
     * @return the mails
     */
    public List<String> getMails() {
        return mails;
    }

    /**
     * @param mails
     *            the mails to set
     */
    public void setMails(List<String> mails) {
        this.mails = mails;
    }

    public List<String> getCcmails() {
        return ccmails;
    }

    public void setCcmails(List<String> ccmails) {
        this.ccmails = ccmails;
    }

    public List<String> getBccmails() {
        return bccmails;
    }

    public void setBccmails(List<String> bccmails) {
        this.bccmails = bccmails;
    }

}
