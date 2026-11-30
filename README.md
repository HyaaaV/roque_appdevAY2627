LabAct2: ConstraintLayout works best for connecting elements 
on the main screen without deep nesting then LinearLayout lines things up neatly 
in a row or column like the stacked detail form and side-by-side buttons,
while RelativeLayout positions items next to or below each other inside a box
like the station status banner. As for intents, an explicit intent goes 
to a specific screen we name—like opening StationDetailActivity when 
tapping Inspect—while an implicit intent asks the phone to pick an app for 
an action, such as sharing the status report or dialing support.