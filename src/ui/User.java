/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ui;

/**
 *
 * @author Martinz Luther
 */
class User {
    
    private final String id, lastName, firstName, sex, dob,tel,status,stateOfOrigin,height, rank,department, dateRecruited , qualification, remark ;
    
    private final byte[] image;
   
    User(String uId, String uLastName, String uFirstName, String uSex, String uDob,String uTel, String uStatus , String uStateOfOrigin,  String uHeight, String uRank, String uDepartment, String uDateRecruited, String uQualification, String uRemark, byte[] uImage)
    {
        this.id=uId;
        this.lastName=uLastName;
        this.firstName=uFirstName;
        this.sex=uSex;
        this.dob=uDob;
        this.tel=uTel;
        this.status=uStatus;
        this.stateOfOrigin=uStateOfOrigin;
        this.height=uHeight;
        this.rank=uRank;
        this.department=uDepartment;
        this.dateRecruited=uDateRecruited;
        this.qualification=uQualification;
        this.remark=uRemark;
        this.image=uImage;
        
    }
    
    
    public String getId(){
        return id;
        
    }
    
    public String getLastName(){
        return lastName;
        
    }
    
    public String getFirstName(){
        return firstName;
        
    }
    
    public String getSex(){
        return sex;
        
    }
    
    public String getDob(){
        return dob;
        
    }
    
    public String getTel(){
        return tel;
        
    }
    public String getStatus(){
        return status;
        
    }
    
    public String getStateOfOrigin(){
        return stateOfOrigin;
        
    }
    
    public String getHeight(){
        return height;
        
    }
    
    public String getRank(){
        return rank;
        
    }
    
    public String getDepartment(){
        return department;
        
    }
    
    public String getDateRecruited(){
        return dateRecruited;
        
    }
    
    public String getQualification(){
        return qualification;
        
    }
    
    public String getRemark(){
        return remark;
        
    }
    
    public byte[] getImage(){
        return image;
    }
    
}
