package model;

public enum Genre {
    Action("Action"),
    Drama("Drama"),
    Comedy("Komedie"),
    Horror("Gyser"),
    Science_fiction("Sci-fi"),
    Fantasy("Fantasi"),
    Romance("Romantik"),
    Western("Western"),
    Musical("Musical"),
    Thriller("Spænding"),
    Crime("Krimi"),
    War("Krig"),
    Documentary("Dokumentar"),
    Mystery("Mysterie"),
    Adventure("Eventyr"),
    Biography("Biografi"),
    History("Historie"),
    Family("Familie"),
    Animation("Animation"),
    Sport("Sport"),
    Superhero("Superhelt"),
    Psychological("Psykologisk"),
    Noir("Noir"),
    Satire("Satire"),
    Political("Politisk"),
    Religious("Religiøs"),
    Spy("Spion"),
    Disaster("Katastrofe"),
    Post_apocalyptic("Postapokalyptisk"),
    Dystopian("Dystopisk"),
    Parody("Parodi"),
    Experimental("Eksperimentel"),
    Reality("Reality"),
    Talk_show("Talk show"),
    Game_show("Spil show"),
    Short("Kort"),
    Lifestyle("Livsstil"),
    Educational("Uddannelse"),
    Historical_fiction("Historisk fiktion"),
    Survival("Overlevelse"),
    Found_footage("Fundet film");

    private String displayName;

    Genre(String displayName)
    {
        this.displayName = displayName;
    }

    public String getDisplayName()
    {
        return displayName;
    }

    @Override
    public String toString()
    {
        return displayName;
    }
}
