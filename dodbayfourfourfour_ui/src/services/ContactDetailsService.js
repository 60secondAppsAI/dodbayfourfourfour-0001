import http from "../http-common"; 

class ContactDetailsService {
  getAllContactDetailss(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/contactDetails/contactDetailss`, searchDTO);
  }
 

  get(contactDetailsId) {
    return this.getRequest(`/contactDetails/${contactDetailsId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/contactDetails?field=${matchData}`, null);
  }

  addContactDetails(data) {
    return http.post("/contactDetails/addContactDetails", data);
  }

  update(data) {
  	return http.post("/contactDetails/updateContactDetails", data);
  }
  
  uploadImage(data,contactDetailsId) {
  	return http.postForm("/contactDetails/uploadImage/"+contactDetailsId, data);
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

export default new ContactDetailsService();
