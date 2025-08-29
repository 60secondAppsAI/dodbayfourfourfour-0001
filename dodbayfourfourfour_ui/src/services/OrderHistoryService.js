import http from "../http-common"; 

class OrderHistoryService {
  getAllOrderHistorys(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/orderHistory/orderHistorys`, searchDTO);
  }
 

  get(orderHistoryId) {
    return this.getRequest(`/orderHistory/${orderHistoryId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/orderHistory?field=${matchData}`, null);
  }

  addOrderHistory(data) {
    return http.post("/orderHistory/addOrderHistory", data);
  }

  update(data) {
  	return http.post("/orderHistory/updateOrderHistory", data);
  }
  
  uploadImage(data,orderHistoryId) {
  	return http.postForm("/orderHistory/uploadImage/"+orderHistoryId, data);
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

export default new OrderHistoryService();
