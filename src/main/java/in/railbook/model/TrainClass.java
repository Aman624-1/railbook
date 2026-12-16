
package in.railbook.model;

import java.math.BigDecimal;

public class TrainClass {

    private int classId;
    private int trainId;
    private String classCode;
    private String className;
    private BigDecimal fare;
    private int availableSeats;

    public TrainClass(int classId, int trainId,
                      String classCode, String className,
                      BigDecimal fare, int availableSeats) {

        this.classId = classId;
        this.trainId = trainId;
        this.classCode = classCode;
        this.className = className;
        this.fare = fare;
        this.availableSeats = availableSeats;
    }

    public int getClassId() {
        return classId;
    }

    public int getTrainId() {
        return trainId;
    }

    public String getClassCode() {
        return classCode;
    }

    public String getClassName() {
        return className;
    }

    public BigDecimal getFare() {
        return fare;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }
}
