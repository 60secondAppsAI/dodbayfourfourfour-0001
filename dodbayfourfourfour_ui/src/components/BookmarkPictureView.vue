<template> 


    <div>
        <div class="row card-container">
            <div class="col bookmark-card" v-for="bookmark in bookmarks" :key="bookmark.bookmarkId">
                <div class="bookmark-info">
                
                         <div class="bookmark-image">
                            <img :src="require('@/assets/a01.png')" alt="Bookmark image" class="bookmark-img" />
                        </div>

  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        bookmarks: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.bookmark-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.bookmark-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.bookmark-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.bookmark-info {
    margin-top: 0px;
}

.bookmark-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.bookmark-details p {
    margin-top: 0px;
    text-align: left;
}

.bookmark-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.bookmark-image {
	height: 200px;

}

.bookmark-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
