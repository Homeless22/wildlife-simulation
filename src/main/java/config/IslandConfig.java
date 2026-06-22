package main.java.config;

public class IslandConfig {
    private int width;
    private int height;

    private IslandConfig() {
    }

    public static IslandConfig.Builder builder() {
        return new IslandConfig().new Builder();
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public class Builder {
        private Builder() {
        }

        public Builder width(int width) {
            IslandConfig.this.width = width;
            return this;
        }

        public Builder height(int height) {
            IslandConfig.this.height = height;
            return this;
        }

        public IslandConfig build() {
            return IslandConfig.this;
        }
    }

    @Override
    public String toString() {
        return "IslandConfig{" +
                "width=" + width +
                ", height=" + height +
                '}';
    }
}
