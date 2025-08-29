import http from "../http-common"; 

class SellerProfileService {
  getAllSellerProfiles(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/sellerProfile/sellerProfiles`, searchDTO);
  }
 

  get(sellerProfileId) {
    return this.getRequest(`/sellerProfile/${sellerProfileId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/sellerProfile?field=${matchData}`, null);
  }

  addSellerProfile(data) {
    return http.post("/sellerProfile/addSellerProfile", data);
  }

  update(data) {
  	return http.post("/sellerProfile/updateSellerProfile", data);
  }
  
  uploadImage(data,sellerProfileId) {
  	return http.postForm("/sellerProfile/uploadImage/"+sellerProfileId, data);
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

export default new SellerProfileService();
