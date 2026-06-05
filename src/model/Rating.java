package model;

public class Rating {

    private int ratingId;
    private int patientId;
    private int hospitalId;
    private int rating;
    private String review;

    public Rating() {
    }

    public Rating(int ratingId, int patientId,
                  int hospitalId, int rating,
                  String review) {

        this.ratingId = ratingId;
        this.patientId = patientId;
        this.hospitalId = hospitalId;
        this.rating = rating;
        this.review = review;
    }

    public int getRatingId() {
        return ratingId;
    }

    public void setRatingId(int ratingId) {
        this.ratingId = ratingId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(int hospitalId) {
        this.hospitalId = hospitalId;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }
}