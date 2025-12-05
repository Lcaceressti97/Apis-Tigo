package tigo.com.hn.gruopsinvoice.model;

import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 * Class AssignAccountModel
 * class that defines the AssignAccountDetail model.
 * @author Leovijil
 */
public class AssignAccountModel {
    @ApiModelProperty(hidden=true,value = "Attribute that determine foo", dataType = "String", allowableValues = "String values available")
    private String foo;
    /** Attribute that determine input*/
    private List<AssignAccountDetailModel> input;

    public List<AssignAccountDetailModel> getInput() {
        return input;
    }

    public void setInput(List<AssignAccountDetailModel> input) {
        this.input = input;
    }

    public String getFoo() {
        return foo;
    }

    public void setFoo(String foo) {
        this.foo = foo;
    }
}
