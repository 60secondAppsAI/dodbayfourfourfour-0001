import http from "../http-common"; 

class DeliveryOptionsService {
  getAllDeliveryOptionss(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/deliveryOptions/deliveryOptionss`, searchDTO);
  }
 

  get(deliveryOptionsId) {
    return this.getRequest(`/deliveryOptions/${deliveryOptionsId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/deliveryOptions?field=${matchData}`, null);
  }

  addDeliveryOptions(data) {
    return http.post("/deliveryOptions/addDeliveryOptions", data);
  }

  update(data) {
  	return http.post("/deliveryOptions/updateDeliveryOptions", data);
  }
  
  uploadImage(data,deliveryOptionsId) {
  	return http.postForm("/deliveryOptions/uploadImage/"+deliveryOptionsId, data);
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

export default new DeliveryOptionsService();
