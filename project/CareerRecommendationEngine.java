package com.SP25bcs136.project;

import java.util.ArrayList;
import java.util.List;

public class CareerRecommendationEngine {

    public static List<String> getFieldDescriptions(FieldType f) {
        List<String> desc = new ArrayList<>();
        switch (f) {
            case ENGINEERING:
                desc.add("Design, build and maintain structures, machines or systems.");
                desc.add("Good for analytical and practical minds.");
                break;
            case SCIENCE:
                desc.add("Research and explain natural phenomena.");
                desc.add("Good for curious, patient, and observant minds.");
                break;
            case MEDICAL:
                desc.add("Health sciences, requires empathy and strong attention to detail.");
                break;
            case ARTS:
                desc.add("Creative expression: visual arts, music, writing, design.");
                break;
            case BUSINESS:
                desc.add("Management, entrepreneurship, finance, and operations.");
                break;
            case TECHNOLOGY:
                desc.add("Software, systems, and applied computing.");
                break;
            case MEDIA_DESIGN:
                desc.add("Photography, film, graphic design and multimedia.");
                break;
            case SOCIAL_SCIENCE:
                desc.add("Study of society, behaviour, and institutions (sociology, anthropology).");
                break;
            case TEACHING:
                desc.add("Education and training careers.");
                break;
            case SKILLED_TRADES:
                desc.add("Trade skills and vocational careers (electrician, plumber, crafts).");
                break;
            case LAW:
                desc.add("Legal practice, advocacy, policy and governance.");
                break;
            default:
                desc.add("General career advice.");
        }
        return desc;
    }

    public static List<FieldType> recommendTopN(List<FieldScore> sortedScores, int n) {
        List<FieldType> out = new ArrayList<>();
        for (int i = 0; i < Math.min(n, sortedScores.size()); i++) {
            out.add(sortedScores.get(i).getField());
        }
        return out;
    }
}

