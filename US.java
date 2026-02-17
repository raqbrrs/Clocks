package q3;


public non-sealed class US extends Clock {

    private String periodIndicator;
    
      /**
     * @return the periodIndicator
     */
    public String getPeriodIndicator() {
        return periodIndicator;
    }

   public void setAfterMidday(){
       this.periodIndicator = "PM";
   }
   
   public void setBeforeMidday(){
       this.periodIndicator = "AM";
   }
   
   
 
    

    public void setHour(int hour) {
        this.periodIndicator = ("AM");

        if ((hour > 12) && (hour <= 23)) {
            this.hour = hour - 12;
            this.periodIndicator = ("PM");
        } else if (hour >= 24) {
            this.hour = 0;
        } else {
            this.hour = hour;
        }
    }

    
    
    
    
    @Override
    public Clock convert(final Clock clock) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
   
    
    }

  @Override
  public String getTime(){
      return super.getTime() + ""+ this.periodIndicator;
  } 
}


