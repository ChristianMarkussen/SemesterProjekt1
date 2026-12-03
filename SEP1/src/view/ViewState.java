package view;

import model.*;

public class ViewState
{
  private MSA selectedMSA;

  public ViewState()
  {
    this.selectedMSA = null;
  }

  public void setSelectedMSA(MSA msa)
  {
    this.selectedMSA = msa;
  }

  public MSA getSelectedMSA()
  {
    return selectedMSA;
  }
}
