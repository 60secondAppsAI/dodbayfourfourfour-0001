<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <bookmark-table
            v-if="bookmarks && bookmarks.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:bookmarks="bookmarks"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-bookmarks="getAllBookmarks"
             >

            </bookmark-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import BookmarkTable from "@/components/BookmarkTable";
import BookmarkService from "../services/BookmarkService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    BookmarkTable,
  },
  data() {
    return {
      bookmarks: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllBookmarks(sortBy='bookmarkId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await BookmarkService.getAllBookmarks(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.bookmarks.length) {
					this.bookmarks = response.data.bookmarks;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching bookmarks:", error);
        }
        
      } catch (error) {
        console.error("Error fetching bookmark details:", error);
      }
    },
  },
  mounted() {
    this.getAllBookmarks();
  },
  created() {
    this.$root.$on('searchQueryForBookmarksChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllBookmarks();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllBookmarks('bookmarkId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
