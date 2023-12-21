<%-- 
    Document    : fn_jquery_button.jsp
    Created     : Harvy Louise Torres
    Description : This module contains all the function for the button
    History     : 

    Date           User                 Comments
    03.07.2012      HT          Initialization
--%>

<script type="text/javascript">    
    $(document).ready(
            function () {
                $("iframe").each(
                    function() {
                        var ifr_source = $(this).attr('src');
                        var wmode = "wmode=transparent";
                        if(ifr_source.indexOf('?') != -1) $(this).attr('src', ifr_source+'&'+wmode);
                        else $(this).attr('src',ifr_source+'?'+wmode);
                    }
                )
            }
    ); 
</script>