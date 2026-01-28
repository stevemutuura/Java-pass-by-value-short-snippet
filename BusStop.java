
class BusStop {
    private String[] stopTimes = new String[10];
    
    public void setStopTimes(String[] stopTimes) {
	this.stopTimes = new String[stopTimes.length];
	for (int i = 0; i < stopTimes.length; i++) {
	    this.stopTimes[i] = stopTimes[i];
	}
    }

    public String getTimes() {
    	String stopTimesString = "Bus Times:\n";
	for (String stopTime: stopTimes) {
	    stopTimesString += String.format("- %s\n", stopTime);
	}

	return stopTimesString;
    }
}
