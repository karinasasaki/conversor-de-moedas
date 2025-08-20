package api;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

public record Response(@SerializedName("conversion_rates") Map<String, Double> conversionRates) {
}
