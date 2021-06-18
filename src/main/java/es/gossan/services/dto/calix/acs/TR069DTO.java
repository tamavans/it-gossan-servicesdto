package es.gossan.services.dto.calix.acs;

import java.util.List;

public class TR069DTO {
    // Values: GetParameterValues SetParameterValues Reboot FactoryReset
    private String Operation;
    /*
     * A JSON Object that identifies the CPE device which this operation shall be performed against. A CPE device can be identified via one of the
     * following attributes.
     */
    private CPEIdentifierDTO cpeIdentifier;

    /*
     * This field is mandatory for "GetParameterValues" operations, and not applicable to all other operations. The following description was copied
     * from TR-069 Amendment 5 section A.3.2.2 Table 18: “If a Parameter name argument is given as a Partial Path Name, the request is to be
     * interpreted as a request to return all of the Parameters in the branch of the naming hierarchy that shares the same prefix as the argument. A
     * Partial Path Name MUST end with a “.” (dot) after the last node name in the hierarchy. An empty string indicates the top of the name hierarchy.
     * Below is an example of a full Parameter name: "InternetGatewayDevice.DeviceInfo.SerialNumber" Below is an example of a Partial Path Name:
     * "InternetGatewayDevice.DeviceInfo."
     */
    private List<String> parameterNames;

    public TR069DTO() {
    }

    public String getOperation() {
        return Operation;
    }

    public void setOperation(String operation) {
        Operation = operation;
    }

    public CPEIdentifierDTO getCpeIdentifier() {
        return cpeIdentifier;
    }

    public void setCpeIdentifier(CPEIdentifierDTO cpeIdentifier) {
        this.cpeIdentifier = cpeIdentifier;
    }

    public List<String> getParameterNames() {
        return parameterNames;
    }

    public void setParameterNames(List<String> parameterNames) {
        this.parameterNames = parameterNames;
    }

}
