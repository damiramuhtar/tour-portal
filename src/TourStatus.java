public enum TourStatus {
    PLANNED,
    ACTIVE,
    ARCHIVED;

    public boolean canChangeTo(TourStatus next) {
        if (this == PLANNED) return next == ACTIVE || next == ARCHIVED;
        if (this == ACTIVE) return next == ARCHIVED;
        return false;
    }
}
