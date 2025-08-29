<template> 


    <div>
        <div class="row card-container">
            <div class="col contactDetails-card" v-for="contactDetails in contactDetailss" :key="contactDetails.contactDetailsId">
                <div class="contactDetails-info">
                
                         <div class="contactDetails-image">
                            <img :src="require('@/assets/a01.png')" alt="ContactDetails image" class="contactDetails-img" />
                        </div>

        		<div class="contactDetails-name"><a :href="'#contactDetails/' +  contactDetails.contactDetailsId"  target="_blank" class="contactDetails-link">{{ contactDetails.phoneNumber }}</a></div>
		  	  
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
        contactDetailss: Array,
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

.contactDetails-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.contactDetails-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.contactDetails-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.contactDetails-info {
    margin-top: 0px;
}

.contactDetails-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.contactDetails-details p {
    margin-top: 0px;
    text-align: left;
}

.contactDetails-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.contactDetails-image {
	height: 200px;

}

.contactDetails-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
