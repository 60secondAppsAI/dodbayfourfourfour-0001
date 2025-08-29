import http from "../http-common"; 

class SecurityService {
  getAllSecuritys(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/security/securitys`, searchDTO);
  }
 

  get(securityId) {
    return this.getRequest(`/security/${securityId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/security?field=${matchData}`, null);
  }

  addSecurity(data) {
    return http.post("/security/addSecurity", data);
  }

  update(data) {
  	return http.post("/security/updateSecurity", data);
  }
  
  uploadImage(data,securityId) {
  	return http.postForm("/security/uploadImage/"+securityId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new SecurityService();
