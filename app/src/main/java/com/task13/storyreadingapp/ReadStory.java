package com.task13.storyreadingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ReadStory extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_read_story);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button BacK= findViewById(R.id.BTN);
        TextView txtT =findViewById(R.id.txtTitle);
        ImageView imgT= findViewById(R.id.imgTitle);
        TextView txtS= findViewById(R.id.txtStory);

        Bundle extras= getIntent().getExtras();
        String story= "Default Story Text";

        if(extras != null){
           story= extras.getString("KeyStory");

           if(story.equals("StoryA")){
             txtT.setText("The Boy Who Cried Wolf");
             imgT.setImageResource(R.drawable.img);
             txtS.setText("A shepherd boy got bored while watching over the village sheep grazing on the hillside. To entertain himself, he sang out, “Wolf! Wolf! The wolf is chasing the sheep!”  When the villagers heard the cry, they ran up the hill to drive the beast away. But when they arrived, they saw no wolf. The boy just laughed at their angry faces.  “Don’t scream wolf when there is no wolf, boy!” the villagers warned. They angrily went back down the hill.  Later, the shepherd boy cried out once again, “Wolf! Wolf! The wolf is chasing the sheep!” To his amusement, the villagers came running up the hill to scare the wolf away.  As they saw there was no wolf, they said strictly, “Save your frightened cry for when there really is a wolf! Don’t cry ‘wolf’ when there is no wolf!” But the boy grinned at their words while they walked, grumbling down the hill once more.  Eventually, the boy saw a real wolf sneaking around his flock. Alarmed, he jumped to his feet and cried out as loud as he could, “Wolf! Wolf!” But the villagers thought he was fooling them again, and they didn’t come to help.  At sunset, the villagers went looking for the boy who hadn’t returned with their sheep. When they went up the hill, they found him weeping.  “There was a wolf here! The flock is gone! I cried out, ‘Wolf!’ but you didn’t come,” he wailed.  An older man went to comfort the boy. As he put his arm around him, he said, “Nobody believes a liar, even when he is telling the truth.”");
           } else if (story.equals("StoryB")) {
               txtT.setText("The Golden Queen");
               imgT.setImageResource(R.drawable.img_1);
               txtS.setText("There once was a king named Midas who did a good deed for a satyr. To thank him, Dionysus, the god of wine, granted him a wish.\n" +
                       "\n" +
                       "For his wish, Midas asked that whatever he touched would turn to gold. Despite Dionysus trying to warn him, Midas pleaded that this was a fantastic wish, so it was bestowed.\n" +
                       "\n" +
                       "Excited about his newly earned powers, Midas started touching all kinds of things, turning each item into pure gold.\n" +
                       "\n");
           }
           else if (story.equals("StoryC")) {
               txtT.setText("The Proud Rose");
               imgT.setImageResource(R.drawable.img_3);
               txtS.setText("Once upon a time, in a desert far away, there was a rose who was incredibly proud of her beautiful looks. Her only complaint was that she was growing next to an ugly cactus.\n" +
                       "\n" +
                       "Every day, the beautiful rose would insult and mock the cactus about his looks, all while the cactus remained quiet. All the other plants nearby tried to make the rose see sense, but she was too swayed by her own beauty.\n" +
                       "\n" +
                       "One scorching summer, the desert became dry, and there was no water left for the plants. The rose quickly began to wilt. Her beautiful petals dried up, losing their lush color.\n" +
                       "\n" +
                       "Looking to the cactus, she saw a sparrow dip his beak into the cactus to drink some water. Though ashamed, the rose asked the cactus if she could have some water. The kind cactus readily agreed, helping them both through the tough summer as friends.\n" +
                       "\n" +
                       "The Moral");
           }
           else if (story.equals("StoryD")) {
               txtT.setText("The MilkMaid and Her Pail");
               imgT.setImageResource(R.drawable.img_4);
               txtS.setText("One day, Molly the milkmaid filled her pails with milk. Her job was to milk the cows and then bring the milk to the market to sell. Molly loved to think about what to spend her money on.\n" +
                       "\n" +
                       "As she filled the pails with milk and went to market, she again thought of all the things she wanted to buy. As she walked along the road, she thought of buying a cake and a basket full of fresh strawberries.\n" +
                       "\n" +
                       "A little further down the road, she spotted a chicken. She thought, “With the money I get from today, I’m going to buy my own chicken. That chicken will lay eggs; then I can sell milk and eggs and get more money!”\n" +
                       "\n" +
                       "She continued, “With more money, I can buy a fancy dress and make all the other milkmaids jealous.” Out of excitement, Molly started skipping, forgetting about the milk in her pails. Soon, the milk started spilling over the edges, covering Molly.");
           }
           else if (story.equals("StoryE")) {
               txtT.setText("A Wise Old Owl");
               imgT.setImageResource(R.drawable.img_5);
               txtS.setText("There was an old owl who lived in an oak tree. Every day, he observed incidents that occurred around him.\n" +
                       "\n" +
                       "Yesterday, he watched as a young boy helped an older man carry a heavy basket. Today, he saw a young girl shouting at her mother. The more he saw, the less he spoke.\n" +
                       "\n" +
                       "As the days went on, he spoke less but heard more. The old owl heard people talking and telling stories.\n" +
                       "\n" +
                       "He heard a woman saying an elephant jumped over a fence. He heard a man saying that he had never made a mistake.");
           }
        }
        BacK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent ca = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(ca);
            }
        });
    }
}