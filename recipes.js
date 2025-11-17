//Coded by roya!
//FOR KUBEJS

ServerEvents.recipes(event => {
    //remove recipes

    var ci = 'create_ironworks:';
    var ba = 'brass_armor';
    var bra = 'bronze_armor';
    var hamr = '_hammer';
    
    event.remove({output: ci + 'iron' + hamr})

    event.remove({output: 'create:rose_quartz'})
    event.remove({output: 'progression_reborn:iron_upgrade_smithing_template'})
    event.remove({output: 'minecraft:netherite_upgrade_smithing_template'})
    event.remove({output: 'create:electron_tube'})
    event.remove({output: 'minecraft:enchanting_table'})
    
    removeEverything('brass');
    removeEverything('bronze');

    event.remove({output: 'create_ironworks:copper_armor_helmet'})
    event.remove({output: 'create_ironworks:copper_armor_chestplate'})
    event.remove({output: 'create_ironworks:copper_armor_leggings'})
    event.remove({output: 'create_ironworks:copper_armor_boots'})
  event.remove({output: 'create:mechanical_drill'})

  
  
  event.shaped(
    Item.of('minecraft:chain'),
    [
      ' A ',
      ' A ',
      ' A '
    ],
    {
      A: 'create_ironworks:tin_nugget'
    }
  )
  
  event.shaped(
    Item.of('faithfulmace:wind_charge'),
    [
      '   ',
      'BAB',
      '   '
    ],
    {
      A: 'minecraft:fire_charge',
      B: 'minecraft:phantom_membrane'
    }
  )

  event.shaped(
    Item.of('faithfulmace:mace'),
    [
      ' A ',
      'BCB',
      'BCB'
    ],
    {
      A: 'create_ironworks:sturdy_sheet_block',
      B: 'minecraft:phantom_membrane',
      C: 'minecraft:end_rod'
    }
  )
  
  event.shaped(
    Item.of('minecraft:enchanting_table'),
    [
      ' A ',
      'BDB',
      'CCC'
    ],
    {
      A: 'minecraft:enchanted_book',
      B: 'minecraft:emerald',
      C: 'minecraft:obsidian',
      D: 'minecraft:lapis_block'
    }
  )

  event.shaped(
    Item.of('minecraft:saddle'),
    [
      '  A',
      'AAA',
      'ABA'
    ],
    {
      A: 'minecraft:leather',
      B: 'create_ironworks:tin_ingot'
    }
  )

  event.shaped(
    Item.of('create:mechanical_drill'),
    [
      ' A ',
      'ABA',
      'BCB'
    ],
    {
      A: 'minecraft:diamond',
      B: 'create:andesite_alloy',
      C: 'create:andesite_casing'
    }
  )

event.shaped(
  Item.of('minecraft:shears'),
  [
    ' A ',
    '  A',
    '   '
  ],
  {
    A: 'create_ironworks:tin_ingot'
  }
)
  
  event.shaped(
    Item.of('minecraft:stonecutter'),
    [
      ' A ',
      'BBB',
      '   '
    ],
    {
      A: 'create_ironworks:tin_ingot',
      B: 'minecraft:stone'
    }
  )

  event.shaped(
    Item.of('farmersdelight:cooking_pot'),
    [
      'ABA',
      'CDC',
      'CCC'
    ],
    {
      A: 'minecraft:brick',
      B: 'minecraft:wooden_shovel',
      C: 'create_ironworks:tin_ingot',
      D: 'minecraft:water_bucket'
    }
  )
  
    event.shaped(
        Item.of('create_ironworks:copper_armor_helmet'),
        [
            'AAA',
            'A A',
            '   '
        ],
        {
            A: 'create:copper_sheet'
        }
    )

    event.shaped(
        Item.of('create_ironworks:copper_armor_chestplate'),
        [
            'A A',
            'AAA',
            'AAA'
        ],
        {
            A: 'create:copper_sheet'
        }
    )

    event.shaped(
        Item.of('create_ironworks:copper_armor_leggings'),
        [
            'AAA',
            'A A',
            'A A'
        ],
        {
            A: 'create:copper_sheet'
        }
    )

    event.shaped(
        Item.of('create_ironworks:copper_armor_boots'),
        [
            '   ',
            'A A',
            'A A'
        ],
        {
            A: 'create:copper_sheet'
        }
    )

  event.remove({output:'minecraft:rail'})

    event.shaped(
        Item.of('minecraft:rail', 32),
        [
            'A A',
            'ABA',
            'A A'
        ],
        {
            A: 'minecraft:iron_ingot',
            B: 'minecraft:stick'
        }
    )

  event.shaped(
        Item.of('minecraft:rail', 32),
        [
            'A A',
            'ABA',
            'A A'
        ],
        {
            A: 'create_ironworks:tin_ingot',
            B: 'minecraft:stick'
        }
    )

    event.shaped(
        Item.of('create:electron_tube', 1),
        [
            ' A ',
            ' B ',
            '   '
        ],
        {
            A: 'create:rose_quartz',
            B: 'create:iron_sheet'
        }
    )

    event.shapeless(
        Item.of('create:rose_quartz', 4),
        [
            '4x minecraft:quartz',
            '1x progression_reborn:rose_ingot',
        ]
    )

    event.shaped(
        Item.of('minecraft:netherite_upgrade_smithing_template', 1),
        [
            '   ',
            ' A ',
            'BBB'
        ],
        {
            A: 'minecraft:diamond_block',
            B: 'minecraft:netherite_scrap'
        }
    )

    event.shapeless(
        Item.of('minecraft:netherite_upgrade_smithing_template', 2),
        [
            'minecraft:netherite_upgrade_smithing_template',
            'minecraft:netherite_scrap'
        ]
    )

    event.shaped(
        Item.of('progression_reborn:iron_upgrade_smithing_template', 1),
        [
            ' A ',
            'CCC',
            'BBB'
        ],
        {
            A: 'minecraft:copper_block',
            B: 'create:bronze_sheet',
            C: 'create:iron_sheet'
        }
    )

    event.shapeless(
        Item.of('progression_reborn:iron_upgrade_smithing_template', 2),
        [
            'progression_reborn:iron_upgrade_smithing_template',
            'progression_reborn:iron_alloy'
        ]
    )

  event.smithing(
    'create_ironworks:iron_hammer',
    'create_ironworks:copper_hammer',
    'progression_reborn:iron_upgrade_smithing_template',
    'minecraft:iron_block'
  )

  event.smithing(
    'create_ironworks:brass_hammer',
    'create_ironworks:copper_hammer',
    'progression_reborn:iron_upgrade_smithing_template',
    'create:brass_block'
  )

    event.smithing(
    'create_ironworks:bronze_hammer',
    'create_ironworks:copper_hammer',
    'progression_reborn:iron_upgrade_smithing_template',
    'create_ironworks:bronze_block'
  )

    smithEverything('iron');
    smithEverything('brass');
    smithEverything('bronze');

    function smithEverything(material) {
        smith('pickaxe', material);
        smith('sword', material);
        smith('axe', material);
        smith('shovel', material);
        smith('hoe', material);

        smith('chestplate', material);
        smith('boots', material);
        smith('leggings', material);
        smith('helmet', material);
    }

    function smith(item, material) {
        var prefix = '';
        var inputPrefix = 'create_ironworks:copper_';
        var addition = ''


        if (material == 'iron') 
            {prefix = 'minecraft:iron_'; addition = 'minecraft:iron_ingot';}
        else if (material == 'brass') 
            {prefix = 'create_ironworks:brass_'; addition = 'create:brass_ingot'; }
        else if (material == 'bronze')
            {prefix = 'create_ironworks:bronze_'; addition = 'create_ironworks:bronze_ingot'; }

        if (item == 'hammer')
        { prefix = 'create_ironworks:' + material + '_';}

        else if(item == 'chestplate' || item == 'boots' || item == 'leggings' || item == 'helmet') 
            {   
                if(material == 'brass') 
                {
                    prefix += 'armor_';
                    addition = 'create:brass_sheet';
                }
                else if(material == 'bronze')
                {
                    prefix += 'armor_';
                    addition = 'create_ironworks:bronze_sheet';
                }
                
                else addition = 'create:iron_sheet';

                inputPrefix += 'armor_';
            }

        event.smithing(
            prefix + item,
            'progression_reborn:iron_upgrade_smithing_template',
            inputPrefix + item,
            addition
        )
    }

    function removeEverything(material) {
        var prefix = '';
        var armor = '';
        if(material == 'brass' || material == 'bronze') {
            prefix = 'create_ironworks:';
            armor = '_armor';
        }
        else prefix = 'minecraft:';

        event.remove({output: prefix + material + '_sword'})
        event.remove({output: prefix + material + '_pickaxe'})
        event.remove({output: prefix + material + '_axe'})
        event.remove({output: prefix + material + '_shovel'})
        event.remove({output: prefix + material + '_hoe'})
        event.remove({output: prefix + material + '_hammer'})

        event.remove({output: prefix + material + armor + '_chestplate'})
        event.remove({output: prefix + material + armor + '_boots'})
        event.remove({output: prefix + material + armor + '_leggings'})
        event.remove({output: prefix + material + armor + '_helmet'})
    }

})