package com.codesmells.demo.long_parameter_list;

public class LongParameterList {


    private String title;
    private String format;
    private boolean includeCharts;
    private boolean includeSummary;
    private int maxItems;
    private String locale;
    private boolean draft;

    public LongParameterList(
            String title,
            String format,
            boolean includeCharts,
            boolean includeSummary,
            int maxItems,
            String locale,
            boolean draft) {

        this.title = title;
        this.format = format;
        this.includeCharts = includeCharts;
        this.includeSummary = includeSummary;
        this.maxItems = maxItems;
        this.locale = locale;
        this.draft = draft;
    }
}
