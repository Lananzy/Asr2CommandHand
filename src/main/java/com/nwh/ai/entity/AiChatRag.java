package com.nwh.ai.entity;

import com.nwh.framework.pk.annotations.EnumType;
import com.nwh.framework.pk.annotations.PK;
import lombok.AllArgsConstructor;

import java.io.Serializable;
@PK(tableName = "AiChatRag", field = "id",type = EnumType.uuid )
@AllArgsConstructor
public class AiChatRag implements Serializable {
    /**
     * 
     */
    private String id;

    /**
     * 向量类型|知识库查询|数据库查询|页面跳转|minio文件
     */
    private String type;

    /**
     * minio文件|读文件切分向量
     */
    private String fileId;

    /**
     * minio文件|不走附件上传时从数据库配置minio路径
     */
    private String filePath;

    /**
     * 需要切分向量的命令元数据文本内容
     */
    private String textSegment;

    /**
     * 命令指向结果|提示词|sql|页面路由
     */
    private String finalTarget;

    private static final long serialVersionUID = 1L;



    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getTextSegment() {
        return textSegment;
    }

    public void setTextSegment(String textSegment) {
        this.textSegment = textSegment;
    }

    public String getFinalTarget() {
        return finalTarget;
    }

    public void setFinalTarget(String finalTarget) {
        this.finalTarget = finalTarget;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", type=").append(type);
        sb.append(", fileId=").append(fileId);
        sb.append(", filePath=").append(filePath);
        sb.append(", textSegment=").append(textSegment);
        sb.append(", finalTarget=").append(finalTarget);
        sb.append("]");
        return sb.toString();
    }

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        AiChatRag other = (AiChatRag) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getType() == null ? other.getType() == null : this.getType().equals(other.getType()))
            && (this.getFileId() == null ? other.getFileId() == null : this.getFileId().equals(other.getFileId()))
            && (this.getFilePath() == null ? other.getFilePath() == null : this.getFilePath().equals(other.getFilePath()))
            && (this.getTextSegment() == null ? other.getTextSegment() == null : this.getTextSegment().equals(other.getTextSegment()))
            && (this.getFinalTarget() == null ? other.getFinalTarget() == null : this.getFinalTarget().equals(other.getFinalTarget()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getType() == null) ? 0 : getType().hashCode());
        result = prime * result + ((getFileId() == null) ? 0 : getFileId().hashCode());
        result = prime * result + ((getFilePath() == null) ? 0 : getFilePath().hashCode());
        result = prime * result + ((getTextSegment() == null) ? 0 : getTextSegment().hashCode());
        result = prime * result + ((getFinalTarget() == null) ? 0 : getFinalTarget().hashCode());
        return result;
    }
}
