
package in.railbook.model;

public class Train {

    private int trainId;
    private String trainNumber;
    private String trainName;
    private String source;
    private String destination;

    public Train(int trainId, String trainNumber,
                 String trainName, String source,
                 String destination) {

        this.trainId = trainId;
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
    }

    public int getTrainId() {
        return trainId;
    }

    public String getTrainNumber() {
        return trainNumber;
    }

    public String getTrainName() {
        return trainName;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }
}
