<template> 


    <div>
        <div class="row card-container">
            <div class="col sellerProfile-card" v-for="sellerProfile in sellerProfiles" :key="sellerProfile.sellerProfileId">
                <div class="sellerProfile-info">
                
                         <div class="sellerProfile-image">
                            <img :src="require('@/assets/a01.png')" alt="SellerProfile image" class="sellerProfile-img" />
                        </div>

        		<div class="sellerProfile-name"><a :href="'#sellerProfile/' +  sellerProfile.sellerProfileId"  target="_blank" class="sellerProfile-link">{{ sellerProfile.rating }}</a></div>
		  	        		<div class="sellerProfile-detail">{{ sellerProfile.bio }}</div>
	  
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
        sellerProfiles: Array,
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

.sellerProfile-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.sellerProfile-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.sellerProfile-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.sellerProfile-info {
    margin-top: 0px;
}

.sellerProfile-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.sellerProfile-details p {
    margin-top: 0px;
    text-align: left;
}

.sellerProfile-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.sellerProfile-image {
	height: 200px;

}

.sellerProfile-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
