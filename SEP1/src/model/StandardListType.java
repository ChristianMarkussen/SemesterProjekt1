package model;

public enum StandardListType
{
    Movie("Film"),
    Series("Serier"),
    Anime("model.Anime"),
    Want_to_see("Vil se"),
    Has_seen("Har set"),
    Favorite("Favoritter");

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
