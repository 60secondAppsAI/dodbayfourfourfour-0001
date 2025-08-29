<template> 


    <div>
        <div class="row card-container">
            <div class="col security-card" v-for="security in securitys" :key="security.securityId">
                <div class="security-info">
                
                         <div class="security-image">
                            <img :src="require('@/assets/a01.png')" alt="Security image" class="security-img" />
                        </div>

        		<div class="security-name"><a :href="'#security/' +  security.securityId"  target="_blank" class="security-link">{{ security.securityQuestion }}</a></div>
		  	        		<div class="security-detail">{{ security.securityAnswer }}</div>
	  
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
        securitys: Array,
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

.security-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.security-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.security-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.security-info {
    margin-top: 0px;
}

.security-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.security-details p {
    margin-top: 0px;
    text-align: left;
}

.security-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.security-image {
	height: 200px;

}

.security-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
