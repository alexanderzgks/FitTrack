package com.example.fittrack.core.model.enums;

public enum Speciality {

    // =============== Γυμναστήριο ===============
    STRENGTH("Ενδυνάμωση"),
    BODYBUILDING("Bodybuilding"),
    POWERLIFTING("Powerlifting"),
    CROSSFIT("CrossFit"),
    FUNCTIONAL_TRAINING("Λειτουργική προπόνηση"),
    CARDIO("Καρδιοαναπνευστική"),
    HIIT("HIIT"),
    WEIGHT_LOSS("Απώλεια βάρους"),

    // =============== Ευλυγισία / Σώμα-Νους ===============
    YOGA("Yoga"),
    PILATES("Pilates"),
    STRETCHING("Διατάσεις"),

    // =============== Αθλήματα ===============
    SWIMMING("Κολύμβηση"),
    RUNNING("Τρέξιμο"),
    CYCLING("Ποδηλασία"),
    TRIATHLON("Τρίαθλο"),
    FOOTBALL("Ποδόσφαιρο"),
    BASKETBALL("Μπάσκετ"),
    VOLLEYBALL("Βόλεϊ"),
    TENNIS("Τένις"),

    // =============== Πολεμικές τέχνες ===============
    BOXING("Πυγμαχία"),
    KICKBOXING("Kickboxing"),
    MARTIAL_ARTS("Πολεμικές τέχνες"),

    // =============== Χορός ===============
    DANCE_FITNESS("Χορευτική γυμναστική"),

    // =============== Ειδικές ομάδες ===============
    REHABILITATION("Αποκατάσταση"),
    SENIOR_FITNESS("Τρίτη ηλικία"),
    PRENATAL_FITNESS("Εγκυμοσύνη"),
    KIDS_FITNESS("Παιδιά");

    private final String displayName;

    Speciality(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}