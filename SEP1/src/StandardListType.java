public enum StandardListType
{
    All("Alle"),
    Movie("Film"),
    Series("Serier"),
    Anime("Anime"),
    Want_to_Watch("Vil se"),
    Has_seen("Har set"),
    Favorite("Favoritter");

//Alex er dum
    private String displayName;


    StandardListType(String displayName)
    {
        this.displayName = displayName;
    }

    public String getDisplayName()
    {
        return displayName;
    }


}
