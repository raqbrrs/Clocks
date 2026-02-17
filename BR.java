package q3;

public non-sealed class BR extends Clock {

    @Override
    public Clock convert(Clock clock) {
        switch (clock) {
            case US us -> {
                this.second = us.getSecond();
                this.minute = us.getMinute();
                
                int h = us.getHour();
                if ("PM".equals(us.getPeriodIndicator()) && h < 12) {
                    this.hour = h + 12;
                } else if ("AM".equals(us.getPeriodIndicator()) && h == 12) {
                    this.hour = 0; // Meia-noite
                } else {
                    this.hour = h;
                }
            }
            case BR br -> {
                this.second = br.getSecond();
                this.minute = br.getMinute();
                this.hour = br.getHour();
            }
        }
        return this;
    }
}