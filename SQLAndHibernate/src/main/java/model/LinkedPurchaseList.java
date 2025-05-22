package model;
import jakarta.persistence.*;
import java.util.Date;
import java.io.Serializable;
import java.util.Objects;


@Entity
@Table(name = "LinkedPurchaseList")
public class LinkedPurchaseList {
  @EmbeddedId
  private LinkedPurchaseKey id;

  public LinkedPurchaseKey getId() { return id; }
  public void setId(LinkedPurchaseKey id) { this.id = id; }
}
