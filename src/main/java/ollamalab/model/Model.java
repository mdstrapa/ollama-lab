package ollamalab.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class Model {
    private String name;
    private String model;

    @JsonProperty("modified_at")
    private String modifiedAt;

    private long size;
    private String digest;
    private Details details;

    public Model() {
    }

    public Model(String name, String model, String modifiedAt, long size, String digest, Details details) {
        this.name = name;
        this.model = model;
        this.modifiedAt = modifiedAt;
        this.size = size;
        this.digest = digest;
        this.details = details;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getModifiedAt() {
        return modifiedAt;
    }

    public void setModifiedAt(String modifiedAt) {
        this.modifiedAt = modifiedAt;
    }

    public long getSize() {
        return size;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public String getDigest() {
        return digest;
    }

    public void setDigest(String digest) {
        this.digest = digest;
    }

    public Details getDetails() {
        return details;
    }

    public void setDetails(Details details) {
        this.details = details;
    }

    @Override
    public String toString() {
        return "Model{" +
                "name='" + name + '\'' +
                ", model='" + model + '\'' +
                ", modifiedAt='" + modifiedAt + '\'' +
                ", size=" + size +
                ", digest='" + digest + '\'' +
                ", details=" + details +
                '}';
    }

    public static class Details {
        @JsonProperty("parent_model")
        private String parentModel;

        private String format;
        private String family;
        private List<String> families;

        @JsonProperty("parameter_size")
        private String parameterSize;

        @JsonProperty("quantization_level")
        private String quantizationLevel;

        public Details() {
        }

        public Details(
                String parentModel,
                String format,
                String family,
                List<String> families,
                String parameterSize,
                String quantizationLevel
        ) {
            this.parentModel = parentModel;
            this.format = format;
            this.family = family;
            this.families = families;
            this.parameterSize = parameterSize;
            this.quantizationLevel = quantizationLevel;
        }

        public String getParentModel() {
            return parentModel;
        }

        public void setParentModel(String parentModel) {
            this.parentModel = parentModel;
        }

        public String getFormat() {
            return format;
        }

        public void setFormat(String format) {
            this.format = format;
        }

        public String getFamily() {
            return family;
        }

        public void setFamily(String family) {
            this.family = family;
        }

        public List<String> getFamilies() {
            return families;
        }

        public void setFamilies(List<String> families) {
            this.families = families;
        }

        public String getParameterSize() {
            return parameterSize;
        }

        public void setParameterSize(String parameterSize) {
            this.parameterSize = parameterSize;
        }

        public String getQuantizationLevel() {
            return quantizationLevel;
        }

        public void setQuantizationLevel(String quantizationLevel) {
            this.quantizationLevel = quantizationLevel;
        }

        @Override
        public String toString() {
            return "Details{" +
                    "parentModel='" + parentModel + '\'' +
                    ", format='" + format + '\'' +
                    ", family='" + family + '\'' +
                    ", families=" + families +
                    ", parameterSize='" + parameterSize + '\'' +
                    ", quantizationLevel='" + quantizationLevel + '\'' +
                    '}';
        }
    }
}