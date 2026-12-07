package com.loanmanagement.model;
import jakarta.persistence.*; import java.math.BigDecimal; import java.util.ArrayList; import java.util.List;
@Entity @Table(name="loans")
public class Loan {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="client_id",nullable=false) private Client client;
 @Column(nullable=false,precision=15,scale=2) private BigDecimal amount;
 @Column(name="interest_rate",nullable=false,precision=5,scale=2) private BigDecimal interestRate;
 @Column(name="duration_months",nullable=false) private Integer durationMonths;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=30) private LoanStatus status;
 @OneToMany(mappedBy="loan") private List<Payment> payments=new ArrayList<>();
 protected Loan() {}
 public Loan(BigDecimal amount,BigDecimal interestRate,Integer durationMonths,LoanStatus status){this.amount=amount;this.interestRate=interestRate;this.durationMonths=durationMonths;this.status=status;}
 public void addPayment(Payment p){payments.add(p);p.setLoan(this);}
 public Long getId(){return id;} public Client getClient(){return client;} public void setClient(Client v){client=v;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;} public BigDecimal getInterestRate(){return interestRate;} public void setInterestRate(BigDecimal v){interestRate=v;}
 public Integer getDurationMonths(){return durationMonths;} public void setDurationMonths(Integer v){durationMonths=v;} public LoanStatus getStatus(){return status;} public void setStatus(LoanStatus v){status=v;} public List<Payment> getPayments(){return payments;}
}
