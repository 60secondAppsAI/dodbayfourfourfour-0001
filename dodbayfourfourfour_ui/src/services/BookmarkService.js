import http from "../http-common"; 

class BookmarkService {
  getAllBookmarks(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/bookmark/bookmarks`, searchDTO);
  }
 

  get(bookmarkId) {
    return this.getRequest(`/bookmark/${bookmarkId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/bookmark?field=${matchData}`, null);
  }

  addBookmark(data) {
    return http.post("/bookmark/addBookmark", data);
  }

  update(data) {
  	return http.post("/bookmark/updateBookmark", data);
  }
  
  uploadImage(data,bookmarkId) {
  	return http.postForm("/bookmark/uploadImage/"+bookmarkId, data);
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

export default new BookmarkService();
