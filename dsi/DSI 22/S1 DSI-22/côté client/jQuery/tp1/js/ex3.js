$(document).ready(function(){
    let $pseudo=$('#pseudo'),
    $mail=$('#mail'),
    $mdp=$("#mdp"),
    $confirmation=$('#confirmation'),
    $envoi=$('#envoi'),
    $reset=$('#effacer'),
    $erreur=$('#erreur'),
    $champ=$('.champ');



    $confirmation.keyup(function () {
        });


    $champ.change(function () {
        if($(this).val() ===''){
            $(this).css({borderColor :'#ccc', color:'#555'})
        }
        else if($(this).val().length <5){
             $(this).css({
                    border:'3px solid red',
                    color:'red'
                })} 
        else{ $(this).css({
                    border:'3px solid green',
                    color:'green'
                })}

        if ($(this).attr('id')==='confirmation') {
            if ($confirmation.val()==$mdp.val()) {
                $confirmation.css({color:'green',border:'3px solid green'})
                }
            else{
                $confirmation.css({border:'3px solid red',color:'red'})
                }
        }
    })



    $envoi.click( function(){
        valid = true;
        if((verifier($pseudo))||(verifier($mail))||(verifier($mdp))||(verifier($confirmation))){
            $.each($champ,function(index,value){
                if(!$(value).val()){
                    $(this).css("border", "2px solid red");
                }
            })
            $erreur.css("display", "block");
            valid=false;
        }
        else if(($pseudo.val().length<5)||($mail.val().length<5)||($mdp.val().length<5)||($confirmation.val().length<5)||($mdp.val()!=$confirmation.val())){
            $erreur.css("display", "none");
            valid=false;
        }
        return valid;
    });

    //done
    $('#effacer').click(function () {
        $champ.css({borderColor :'#ccc', color:'#555'})
        $champ.val(' ')
        $erreur.hide()
    });

    function verifier(champ){
        if(champ.val().length==0){
            return true;
        }
        else{
            return false;
        }
    }

})

        