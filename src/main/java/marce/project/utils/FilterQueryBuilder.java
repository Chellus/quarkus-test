package marce.project.utils;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FilterQueryBuilder {
    private FilterQueryBuilder() {}

    public record QuerySpec(String hql, Map<String, Object> params) {}

    public static QuerySpec build(Object filterDto) {
        var conditions = new ArrayList<String>();
        var params     = new HashMap<String, Object>();

        for (Field field : filterDto.getClass().getDeclaredFields()) {
            var annotation = field.getAnnotation(FilterField.class);
            if (annotation == null) continue;

            field.setAccessible(true);
            Object value;
            try { value = field.get(filterDto); }
            catch (IllegalAccessException e) { continue; }

            if (value == null ||
                    (value instanceof String s && s.isBlank()) ||
                    (value instanceof List<?> l && l.isEmpty()))
                continue;

            String col       = annotation.column().isBlank() ? field.getName() : annotation.column();
            String paramKey  = field.getName();
            String condition = buildCondition(col, paramKey, annotation.op(), value, params);
            conditions.add(condition);
        }

        String hql = conditions.isEmpty() ? "1=1" : String.join(" and ", conditions);
        return new QuerySpec(hql, params);
    }

    public static String toReadableSQL(String hql, Map<String, Object> params) {
        String where = hql;
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            String placeholder = ":" + entry.getKey();
            String value;

            if (entry.getValue() instanceof List<?> list) {
                value = list.stream()
                        .map(v -> v instanceof String ? "'" + v + "'" : String.valueOf(v))
                        .collect(Collectors.joining(", ", "(", ")"));
            } else {
                value = entry.getValue() instanceof String
                        ? "'" + entry.getValue() + "'"
                        : String.valueOf(entry.getValue());
            }

            where = where.replace(placeholder, value);
        }
        return where;
    }

    private static String buildCondition(String col, String key,
                                         FilterField.Op op, Object value,
                                         Map<String, Object> params) {
        return switch (op) {
            case EQ   -> {
                params.put(key, value);
                yield col + " = :" + key;
            }

            case LIKE -> {
                params.put(key, "%" + ((String) value).toLowerCase() + "%");
                yield "lower(" + col + ") like :" + key;
            }

            case GTE  -> {
                params.put(key, value);
                yield col + " >= :" + key;
            }

            case LTE  -> {
                params.put(key, value);
                yield col + " <= :" + key;
            }

            case IN   -> {
                params.put(key, value);
                yield col + " in :" + key;
            }
        };
    }
}
