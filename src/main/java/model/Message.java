package model;

import java.sql.Timestamp;
import java.util.List;

public class Message {
    private Integer id;
    private Integer senderId;
    private Integer receiverId;
    private String content;
    private Timestamp createdAt;
    private String mediaUrl;              // NULL, якщо немає файла
    private String mediaType;             // IMAGE | VIDEO | AUDIO | NULL
    private boolean read;                 // is_read

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getSenderId() { return senderId; }
    public void setSenderId(Integer senderId) { this.senderId = senderId; }

    public Integer getReceiverId() { return receiverId; }
    public void setReceiverId(Integer receiverId) { this.receiverId = receiverId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public String getMediaUrl() { return mediaUrl; }
    public void setMediaUrl(String mediaUrl) { this.mediaUrl = mediaUrl; }

    public String getMediaType() { return mediaType; }
    public void setMediaType(String mediaType) { this.mediaType = mediaType; }

    public boolean isRead() { return read; }
    public void setRead(boolean read) { this.read = read; }

    /* --------- простий JSON без зовнішніх бібліотек --------- */
    private static String esc(String s){
        if (s == null) return "";
        return s.replace("\\","\\\\").replace("\"","\\\"")
                .replace("\n","\\n").replace("\r","\\r");
    }

    public String toJson() {
        StringBuilder sb = new StringBuilder("{");
        sb.append("\"id\":").append(id == null ? "null" : id).append(',');
        sb.append("\"from\":").append(senderId).append(',');
        sb.append("\"to\":").append(receiverId).append(',');
        sb.append("\"text\":\"").append(esc(content)).append("\",");
        sb.append("\"createdAt\":\"").append(createdAt == null ? "" : createdAt).append("\",");
        sb.append("\"mediaUrl\":\"").append(mediaUrl == null ? "" : esc(mediaUrl)).append("\",");
        sb.append("\"mediaType\":\"").append(mediaType == null ? "" : esc(mediaType)).append("\",");
        sb.append("\"read\":").append(read);
        sb.append("}");
        return sb.toString();
    }

    public static String toJsonList(List<Message> list){
        StringBuilder sb = new StringBuilder("[");
        for (int i=0;i<list.size();i++){
            if (i>0) sb.append(',');
            sb.append(list.get(i).toJson());
        }
        sb.append("]");
        return sb.toString();
    }
}
