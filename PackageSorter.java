public final class PackageSorter {
    public static String sort(double width, double height, double length, double mass) {
        if (width < 0 || height < 0 || length < 0 || mass < 0) {
            throw new IllegalArgumentException("Negative values not allowed");
        }
        boolean bulky = (width * height * length >= 1_000_000) ||
                        Math.max(width, Math.max(height, length)) >= 150;
        boolean heavy = mass >= 20;

        if (bulky && heavy) return "REJECTED";
        if (bulky || heavy) return "SPECIAL";
        return "STANDARD";
    }
}
