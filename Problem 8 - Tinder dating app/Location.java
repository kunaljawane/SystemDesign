
public class Location {

    double latitude;
    double longitude;

    public Location() {
        latitude = 0.0;
        longitude = 0.0;
    }

    public Location(double latitute, double logitude) {
        this.latitude = latitute;
        this.longitude = logitude;
    }

    public double distanceInKm(Location loc) {

        final double EARTH_RADIUS = 6371.0;

        double lat1 = Math.toRadians(this.latitude);
        double lon1 = Math.toRadians(this.longitude);

        double lat2 = Math.toRadians(loc.getLatitude());
        double lon2 = Math.toRadians(loc.getLongitude());

        double deltaLat = lat2 - lat1;
        double deltaLon = lon2 - lon1;

        double a = Math.pow(Math.sin(deltaLat / 2), 2)
                + Math.cos(lat1) * Math.cos(lat2)
                * Math.pow(Math.sin(deltaLon / 2), 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS * c;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

}
