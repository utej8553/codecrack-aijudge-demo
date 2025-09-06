package org.utej.codecrackaijudge.Request;

public class ProblemCodeRequest {
    private Long problemId;
    private String problemTitle;
    private String problemDescription;
    private String writtenCode;

    public ProblemCodeRequest(Long problemId, String problemTitle, String problemDescription, String writtenCode) {
        this.problemId = problemId;
        this.problemTitle = problemTitle;
        this.problemDescription = problemDescription;
        this.writtenCode = writtenCode;
    }

    public ProblemCodeRequest() {
    }

    public Long getProblemId() {
        return problemId;
    }

    public void setProblemId(Long problemId) {
        this.problemId = problemId;
    }

    public String getProblemTitle() {
        return problemTitle;
    }

    public void setProblemTitle(String problemTitle) {
        this.problemTitle = problemTitle;
    }

    public String getProblemDescription() {
        return problemDescription;
    }

    public void setProblemDescription(String problemDescription) {
        this.problemDescription = problemDescription;
    }

    public String getWrittenCode() {
        return writtenCode;
    }

    public void setWrittenCode(String writtenCode) {
        this.writtenCode = writtenCode;
    }
}
